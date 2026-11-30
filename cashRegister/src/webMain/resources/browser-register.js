const receiptPrefix = "composexpos.register.receipt.";

function startBrowserRegister(menu, validate, receive) {
  for (const key of Object.keys(localStorage)) {
    if (!key.startsWith(receiptPrefix)) continue;
    const receipt = JSON.parse(localStorage.getItem(key));
    if (receipt.order) receive(JSON.stringify(receipt.order));
  }

  const channel = new BroadcastChannel("composexpos.register.v1");
  channel.onmessage = async ({ data }) => {
    if (!data.id) return;
    const reply = (status, text) => channel.postMessage({ replyTo: data.id, status, text });
    try {
      if (data.method === "GET" && data.path === "/health") return reply(200, "ok");
      if (data.method === "GET" && ["/menu", "/dishes"].includes(data.path)) return reply(200, menu());
      if (data.method !== "POST" || data.path !== "/orders") return reply(404, "Unknown operation");
      if (!validate(data.body)) return reply(400, "Invalid order");

      await navigator.locks.request(receiptPrefix, () => {
        const order = JSON.parse(data.body);
        const key = receiptPrefix + order.orderId;
        const existing = localStorage.getItem(key);
        let receipt;
        if (existing !== null) {
          receipt = JSON.parse(existing);
          if (receipt.payload !== data.body) return reply(409, "Order identity conflict");
        } else {
          const counter = "composexpos.register.lastNumber";
          const number = Number(localStorage.getItem(counter) || 21) + 1;
          if (!Number.isSafeInteger(number)) throw new Error("Invalid call number");
          localStorage.setItem(counter, String(number));
          order.callNumber = number;
          order.acceptedAtMillis = Date.now();
          order.status = order.paymentStatus || order.status || "UNPAID";
          receipt = { number, payload: data.body, order };
          localStorage.setItem(key, JSON.stringify(receipt));
        }
        if (receipt.order) receive(JSON.stringify(receipt.order));
        reply(200, JSON.stringify({ status: "ok", callNumber: receipt.number }));
      });
    } catch (error) {
      reply(503, String(error));
    }
  };
}

function updateBrowserReceipt(id, orderJson) {
  const key = receiptPrefix + id;
  const raw = localStorage.getItem(key);
  if (raw === null) return;
  const receipt = JSON.parse(raw);
  receipt.order = JSON.parse(orderJson);
  localStorage.setItem(key, JSON.stringify(receipt));
}
