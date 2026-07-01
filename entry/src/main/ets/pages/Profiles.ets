interface ProfileParam {
  name: string;
}

@Component
export struct Profiles {
  @Consume('navPathStack') pageStack: NavPathStack;
  @State profiles: string[] = ["config.yaml", "subscribe_1.yaml"];

  @Builder itemEnd(index: number) {
    Row() {
      Button("Delete").backgroundColor(Color.Red).onClick(() => {
        this.profiles.splice(index, 1);
      })
    }.padding(4)
  }

  build() {
    Column() {
      Row() {
        Text("Profiles")
          .fontSize(28)
          .fontWeight(FontWeight.Bold)
        Blank()
        Button("+")
          .fontSize(24)
          .backgroundColor(Color.Transparent)
          .fontColor('#1698CE')
          .onClick(() => {
            this.pageStack.pushPathByName("ProfileEditor", null);
          })
      }.width('90%').padding({ top: 30, bottom: 20 })

      List({ space: 15 }) {
        ForEach(this.profiles, (item: string, index: number) => {
          ListItem() {
            Row() {
              Column({ space: 4 }) {
                Text(item).fontSize(18).fontWeight(FontWeight.Medium)
                Text("Last updated: Just now").fontSize(12).fontColor(Color.Gray)
              }.alignItems(HorizontalAlign.Start)
              
              Blank()
              
              Image($r('sys.media.ohos_ic_public_edit'))
                .width(24).height(24).fillColor('#1698CE')
                .onClick(() => {
                  this.pageStack.pushPathByName("ProfileEditor", { name: item } as ProfileParam);
                })
            }
            .width('90%')
            .padding(15)
            .backgroundColor(Color.White)
            .borderRadius(12)
            .shadow({ radius: 5, color: '#e0e0e0', offsetX: 0, offsetY: 2 })
          }
          .swipeAction({ end: this.itemEnd(index) })
        })
      }
      .width('100%')
      .alignListItem(ListItemAlign.Center)
      .padding({ bottom: 100 })
    }
    .width('100%')
    .height('100%')
    .backgroundColor('#f5f5f5')
  }
}
