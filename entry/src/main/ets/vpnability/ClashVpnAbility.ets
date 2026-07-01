import VpnExtensionAbility from '@ohos.app.ability.VpnExtensionAbility';
import { vpnExtension } from '@kit.NetworkKit';
import { Want } from '@kit.AbilityKit';
import { connection } from '@kit.NetworkKit';
import clashNative from 'libclash.so';

export default class ClashVpnAbility extends VpnExtensionAbility {
  private vpnConnection: vpnExtension.VpnConnection | null = null;

  onCreate(want: Want): void {
    console.info('ClashVpnAbility onCreate');
    this.vpnConnection = vpnExtension.createVpnConnection(this.context);
  }

  async onConnect(want: Want): Promise<void> {
    console.info('ClashVpnAbility onConnect');
    
    // Set up VPN configurations: tun, IP, routing
    let tunAddress: connection.NetAddress = { address: '172.19.0.1', family: 1 };
    let tunLink: connection.LinkAddress = { address: tunAddress, prefixLength: 24 };

    let destAddress: connection.NetAddress = { address: '0.0.0.0', family: 1 };
    let destLink: connection.LinkAddress = { address: destAddress, prefixLength: 0 };
    let gatewayAddress: connection.NetAddress = { address: '0.0.0.0', family: 1 };

    let config: vpnExtension.VpnConfig = {
      addresses: [tunLink],
      routes: [{
        interface: 'tun0',
        destination: destLink,
        gateway: gatewayAddress,
        hasGateway: false,
        isDefaultRoute: true
      }],
      mtu: 1500,
      dnsAddresses: ['8.8.8.8']
    };

    try {
      let fd: number = await this.vpnConnection!.create(config);
      console.info('VPN create success, fd: ' + fd);
      
      // Pass the File Descriptor to the native clash core layer
      clashNative.startVpn(fd);
    } catch (err) {
      console.error('VPN create fail: ' + JSON.stringify(err));
    }
  }

  onDisconnect(want: Want): void {
    console.info('ClashVpnAbility onDisconnect');
    clashNative.stopVpn();
    this.vpnConnection?.destroy().then(() => {
        console.info('VPN destroyed');
    }).catch((err: Error) => {
        console.error('VPN destroy failed: ' + JSON.stringify(err));
    });
  }

  onDestroy(): void {
    console.info('ClashVpnAbility onDestroy');
  }
}
