import { vpnExtension } from '@kit.NetworkKit';
import { Want, common } from '@kit.AbilityKit';
import clashNative from 'libclash.so';
import {
  LineChart,
  LineChartModel,
  LineData,
  LineDataSet,
  EntryOhos,
  JArrayList,
  ILineDataSet,
  Mode
} from '@ohos/mpchart';

interface TrafficEvent {
  type: string;
  up: number;
  down: number;
}

@Component
export struct Dashboard {
  @State isVpnRunning: boolean = false;
  @State activeProfile: string = "config.yaml";
  @State upSpeed: string = "0.0 KB/s";
  @State downSpeed: string = "0.0 KB/s";
  @State totalTraffic: string = "1.2 GB";

  private chartModel: LineChartModel = new LineChartModel();
  private upEntries: JArrayList<EntryOhos> = new JArrayList<EntryOhos>();
  private downEntries: JArrayList<EntryOhos> = new JArrayList<EntryOhos>();
  private timeIndex: number = 0;

  aboutToAppear() {
    this.initChart();
  }

  private initChart() {
    this.chartModel.getDescription()?.setEnabled(false);
    this.chartModel.getAxisRight()?.setEnabled(false);
    this.chartModel.getXAxis()?.setEnabled(false);
    
    // Upload Dataset
    let upDataSet = new LineDataSet(this.upEntries, "Upload");
    upDataSet.setMode(Mode.CUBIC_BEZIER);
    upDataSet.setDrawCircles(false);
    upDataSet.setColorByColor(0xFF4081);
    upDataSet.setLineWidth(2);
    upDataSet.setDrawFilled(true);
    upDataSet.setFillColor(0xFF4081);
    upDataSet.setFillAlpha(80);

    // Download Dataset
    let downDataSet = new LineDataSet(this.downEntries, "Download");
    downDataSet.setMode(Mode.CUBIC_BEZIER);
    downDataSet.setDrawCircles(false);
    downDataSet.setColorByColor(0x3F51B5);
    downDataSet.setLineWidth(2);
    downDataSet.setDrawFilled(true);
    downDataSet.setFillColor(0x3F51B5);
    downDataSet.setFillAlpha(80);

    let dataSets: JArrayList<ILineDataSet> = new JArrayList<ILineDataSet>();
    dataSets.add(downDataSet);
    dataSets.add(upDataSet);

    let lineData = new LineData(dataSets);
    this.chartModel.setData(lineData);
  }

  private updateChart(up: number, down: number) {
    this.timeIndex++;
    this.upEntries.add(new EntryOhos(this.timeIndex, up));
    this.downEntries.add(new EntryOhos(this.timeIndex, down));

    if (this.upEntries.size() > 20) {
      this.upEntries.removeIndex(0);
      this.downEntries.removeIndex(0);
    }
    
    this.chartModel.notifyDataSetChanged();
    this.chartModel.invalidate();
    
    this.upSpeed = `${up} KB/s`;
    this.downSpeed = `${down} KB/s`;
  }

  private startVpn() {
    let context = getContext(this) as common.UIAbilityContext;
    let want: Want = {
      deviceId: "",
      bundleName: "com.github.kr328.clash.harmony",
      abilityName: "ClashVpnAbility"
    };
    
    // Register NAPI callback for traffic events
    clashNative.registerCallback((eventJson: string) => {
      try {
        let event: TrafficEvent = JSON.parse(eventJson) as TrafficEvent;
        if (event.type === "traffic") {
          this.updateChart(event.up, event.down);
        }
      } catch (e) {
        console.error('Parse error: ' + (e as Error).message);
      }
    });

    vpnExtension.startVpnExtensionAbility(want).then(() => {
      this.isVpnRunning = true;
    }).catch((error: Error) => {
      console.error('Start VPN failed: ' + error.message);
    });
  }

  private stopVpn() {
    let context = getContext(this) as common.UIAbilityContext;
    let want: Want = {
      deviceId: "",
      bundleName: "com.github.kr328.clash.harmony",
      abilityName: "ClashVpnAbility"
    };
    vpnExtension.stopVpnExtensionAbility(want).then(() => {
      this.isVpnRunning = false;
      clashNative.stopVpn(); // Manually stop native mock thread
    }).catch((error: Error) => {
      console.error('Stop VPN failed: ' + error.message);
    });
  }

  build() {
    Scroll() {
      Column({ space: 16 }) {
        Text("Overview")
          .fontSize(28)
          .fontWeight(FontWeight.Bold)
          .width('100%')
          .padding({ left: 20, top: 20 })

        // Status Card
        Row() {
          Column({ space: 4 }) {
            Text("Status").fontSize(14).fontColor(Color.Gray)
            Text(this.isVpnRunning ? "Running" : "Stopped")
              .fontSize(22)
              .fontWeight(FontWeight.Medium)
              .fontColor(this.isVpnRunning ? Color.Green : Color.Black)
          }.alignItems(HorizontalAlign.Start)
          
          Blank()
          
          Button(this.isVpnRunning ? "Stop" : "Start")
            .fontSize(16)
            .onClick(() => { this.isVpnRunning ? this.stopVpn() : this.startVpn(); })
        }
        .width('90%')
        .padding(20)
        .backgroundColor(Color.White)
        .borderRadius(16)
        .shadow({ radius: 5, color: '#e0e0e0', offsetY: 2 })

        // Traffic Chart (mpchart)
        Column() {
          Row() {
            Column() {
              Text("Upload").fontSize(12).fontColor(Color.Gray)
              Text(this.upSpeed).fontSize(16).fontColor('#FF4081')
            }.alignItems(HorizontalAlign.Start)
            Blank()
            Column() {
              Text("Download").fontSize(12).fontColor(Color.Gray)
              Text(this.downSpeed).fontSize(16).fontColor('#3F51B5')
            }.alignItems(HorizontalAlign.End)
          }.width('100%').padding({ bottom: 10 })
          
          // MpChart LineChart view
          LineChart({ model: this.chartModel })
            .width('100%')
            .height(150)
            
          Text(`Total: ${this.totalTraffic}`)
            .fontSize(12)
            .fontColor(Color.Gray)
            .margin({ top: 10 })
        }
        .width('90%')
        .padding(20)
        .backgroundColor(Color.White)
        .borderRadius(16)
        .shadow({ radius: 5, color: '#e0e0e0', offsetY: 2 })

        // Providers & Listeners
        Row() {
          Text("Active Listeners").fontSize(16).fontWeight(FontWeight.Bold)
          Blank()
          Text("3").fontSize(16).fontColor(Color.Gray)
        }.width('90%').padding({ top: 10 })
        
        Row() {
          Text("Active Providers").fontSize(16).fontWeight(FontWeight.Bold)
          Blank()
          Text("1").fontSize(16).fontColor(Color.Gray)
        }.width('90%')

      }
      .width('100%')
      .padding({ bottom: 100 })
    }
    .width('100%')
    .height('100%')
    .backgroundColor('#f5f5f5')
  }
}
