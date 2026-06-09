@Component
export struct Settings {
  @State allowLan: boolean = false;
  @State autoStart: boolean = false;
  @State ipv6: boolean = false;

  @Builder SectionHeader(title: string) {
    Text(title)
      .fontSize(14)
      .fontColor('#1698CE')
      .fontWeight(FontWeight.Medium)
      .width('90%')
      .padding({ top: 15, bottom: 5, left: 5 })
  }

  build() {
    Column() {
      Text("Settings")
        .fontSize(28)
        .fontWeight(FontWeight.Bold)
        .width('100%')
        .padding({ left: 20, top: 20, bottom: 10 })

      Scroll() {
        Column() {
          // App Settings
          this.SectionHeader("App")
          List({ space: 2 }) {
            ListItem() {
              Row() {
                Text("Auto Start").fontSize(16)
                Blank()
                Toggle({ type: ToggleType.Switch, isOn: this.autoStart })
                  .onChange((v) => this.autoStart = v)
              }.width('100%').padding(15).backgroundColor(Color.White)
            }
            ListItem() {
              Row() {
                Text("Theme").fontSize(16)
                Blank()
                Text("Auto >").fontSize(14).fontColor(Color.Gray)
              }.width('100%').padding(15).backgroundColor(Color.White)
            }
          }.width('90%').borderRadius(12).clip(true)

          // Network Settings
          this.SectionHeader("Network")
          List({ space: 2 }) {
            ListItem() {
              Row() {
                Text("Allow LAN").fontSize(16)
                Blank()
                Toggle({ type: ToggleType.Switch, isOn: this.allowLan })
                  .onChange((v) => this.allowLan = v)
              }.width('100%').padding(15).backgroundColor(Color.White)
            }
            ListItem() {
              Row() {
                Text("IPv6").fontSize(16)
                Blank()
                Toggle({ type: ToggleType.Switch, isOn: this.ipv6 })
                  .onChange((v) => this.ipv6 = v)
              }.width('100%').padding(15).backgroundColor(Color.White)
            }
            ListItem() {
              Row() {
                Text("Routing").fontSize(16)
                Blank()
                Text("Rule >").fontSize(14).fontColor(Color.Gray)
              }.width('100%').padding(15).backgroundColor(Color.White)
            }
          }.width('90%').borderRadius(12).clip(true)

          // Overrides
          this.SectionHeader("Overrides")
          List({ space: 2 }) {
            ListItem() {
              Row() {
                Text("DNS").fontSize(16)
                Blank()
                Text("System >").fontSize(14).fontColor(Color.Gray)
              }.width('100%').padding(15).backgroundColor(Color.White)
            }
          }.width('90%').borderRadius(12).clip(true)
        }
        .width('100%')
        .padding({ bottom: 100 })
      }.scrollBar(BarState.Off)
    }
    .width('100%')
    .height('100%')
    .backgroundColor('#f5f5f5')
  }
}
