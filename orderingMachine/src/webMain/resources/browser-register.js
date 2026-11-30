// A private reply channel per request keeps simultaneous kiosks independent.
function requestBrowserRegister(method, path, body, timeout) {
  return new Promise((resolve) => {
    const channel = new BroadcastChannel("composexpos.register.v1");
    const id = crypto.randomUUID();
    function finish(status, text) {
      clearTimeout(timer);
      channel.close();
      resolve(new Response(text, { status }));
    }
    const timer = setTimeout(() => finish(503, "Open CashRegister in another tab"), timeout);
    channel.onmessage = ({ data }) => {
      if (data.replyTo === id) finish(data.status, data.text);
    };
    channel.postMessage({ id, method, path, body });
  });
}
