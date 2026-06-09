@Component
export struct ProfileEditor {
  @Consume('navPathStack') pageStack: NavPathStack;
  @State profileName: string = "";
  @State profileUrl: string = "";
  @State autoUpdate: number = 0; // minutes

  build() {
    NavDestination() {
      Column({ space: 20 }) {
        // Header
        Row() {
          Text("← Back")
            .fontSize(16)
            .fontColor('#1698CE')
            .onClick(() => {
              this.pageStack.pop();
            })
          Blank()
          Text("Save")
            .fontSize(16)
            .fontColor('#1698CE')
            .onClick(() => {
              this.pageStack.pop();
            })
        }.width('90%').padding({ top: 20, bottom: 10 })

        Text("Edit Profile")
          .fontSize(28)
          .fontWeight(FontWeight.Bold)
          .width('90%')

        // Form
        Column({ space: 15 }) {
          TextInput({ placeholder: "Name", text: this.profileName })
            .onChange((value: string) => { this.profileName = value })
            .backgroundColor(Color.White)

          TextInput({ placeholder: "URL (Subscription)", text: this.profileUrl })
            .onChange((value: string) => { this.profileUrl = value })
            .backgroundColor(Color.White)

          Row() {
            Text("Auto Update (minutes)")
            Blank()
            TextInput({ text: this.autoUpdate.toString() })
              .type(InputType.Number)
              .width(80)
              .onChange((value: string) => { this.autoUpdate = parseInt(value) || 0 })
          }.width('100%').padding(10).backgroundColor(Color.White).borderRadius(8)
        }.width('90%')
      }
      .width('100%')
      .height('100%')
      .backgroundColor('#f5f5f5')
    }
    .hideTitleBar(true)
  }
}
