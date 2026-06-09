@Component
export struct Logs {
  @State logs: string[] = [
    "10:00:01 INFO: Clash daemon started",
    "10:00:02 INFO: Loading profile config.yaml",
    "10:00:03 INFO: Started HTTP listener on :8080",
    "10:00:05 INFO: [TCP] 192.168.1.5:54321 --> api.github.com:443 match GeoSite(github) using PROXY",
    "10:00:08 INFO: [UDP] 192.168.1.5:45210 --> 8.8.8.8:53 match MATCH using DIRECT"
  ];

  build() {
    Column() {
      Row() {
        Text("Logs")
          .fontSize(28)
          .fontWeight(FontWeight.Bold)
        Blank()
        Button("Clear")
          .fontSize(14)
          .backgroundColor(Color.Transparent)
          .fontColor('#1698CE')
          .onClick(() => {
            this.logs = [];
          })
      }.width('90%').padding({ top: 30, bottom: 20 })

      List({ space: 5 }) {
        ForEach(this.logs, (log: string) => {
          ListItem() {
            Text(log)
              .fontSize(12)
              .fontFamily("monospace")
              .fontColor(log.includes("ERROR") ? Color.Red : (log.includes("WARN") ? Color.Orange : Color.Black))
              .width('100%')
          }
        })
      }
      .width('90%')
      .height('80%')
      .backgroundColor('#e8e8e8')
      .borderRadius(8)
      .padding(10)
    }
    .width('100%')
    .height('100%')
    .backgroundColor('#f5f5f5')
  }
}
