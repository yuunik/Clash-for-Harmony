import VpnExtensionAbility from '@ohos.app.ability.VpnExtensionAbility';
import vpnExtension from '@ohos.net.vpnExtension';
import clashNative from 'libclash.so';

export default class ClashVpnAbility extends VpnExtensionAbility {
  private vpnConnection: vpnExtension.VpnConnection;

  onCreate(want) {
    console.info('ClashVpnAbility onCreate');
    this.vpnConnection = vpnExtension.createVpnConnection(this.context);
  }

  async onConnect(want) {
    console.info('ClashVpnAbility onConnect');
    
    // Set up VPN configurations: tun, IP, routing
    let config: vpnExtension.VpnConfig = {
      addresses: [{
        address: { address: '172.19.0.1', family: 1 },
        prefixLength: 24
      }],
      routes: [{
        interface: 'tun0',
        destination: { address: '0.0.0.0', family: 1 },
        prefixLength: 0
      }],
      mtu: 1500,
      dnsAddresses: ['8.8.8.8']
    };

    try {
      let fd = await this.vpnConnection.setUp(config);
      console.info('VPN setUp success, fd: ' + fd);
      
      // Pass the File Descriptor to the native clash core layer
      clashNative.startVpn(fd);
    } catch (err) {
      console.error('VPN setUp fail: ' + JSON.stringify(err));
    }
  }

  onDisconnect(want) {
    console.info('ClashVpnAbility onDisconnect');
    clashNative.stopVpn();
    this.vpnConnection.destroy().then(() => {
        console.info('VPN destroyed');
    }).catch((err) => {
        console.error('VPN destroy failed: ' + JSON.stringify(err));
    });
  }

  onDestroy() {
    console.info('ClashVpnAbility onDestroy');
  }
}
