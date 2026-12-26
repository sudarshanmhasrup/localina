// The first UI test also loads Skiko, which takes more than Mocha's 2 seconds on a busy machine.
config.client = config.client || {};
config.client.mocha = Object.assign({}, config.client.mocha, { timeout: 30000 });