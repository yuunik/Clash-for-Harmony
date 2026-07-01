interface ProxyNode {
  name: string;
  ping: number;
  type: string;
}

@Component
export struct Proxies {
  @State groups: string[] = ["PROXY", "DIRECT", "REJECT", "Auto"];
  @State currentGroup: number = 0;
  
  // Dummy node data
  @State nodes: ProxyNode[] = [
    { name: "Node 1 - HK", ping: 45, type: "ss" },
    { name: "Node 2 - SG", ping: 120, type: "vmess" },
    { name: "Node 3 - JP", ping: 80, type: "trojan" },
    { name: "Node 4 - US", ping: 210, type: "ss" }
  ];

  build() {
    Column() {
      Text("Proxies")
        .fontSize(28)
        .fontWeight(FontWeight.Bold)
        .width('100%')
        .padding({ left: 20, top: 20, bottom: 10 })

      // Action Bar
      Row() {
        Button("URL Test (Ping All)")
          .fontSize(14)
          .backgroundColor('#e0e0e0')
          .fontColor(Color.Black)
      }.width('90%').justifyContent(FlexAlign.End).margin({ bottom: 10 })

      // Proxy Groups Horizontal Scroll
      Scroll() {
        Row({ space: 10 }) {
          ForEach(this.groups, (group: string, index: number) => {
            Text(group)
              .padding({ left: 16, right: 16, top: 8, bottom: 8 })
              .backgroundColor(this.currentGroup === index ? '#1698CE' : '#e0e0e0')
              .fontColor(this.currentGroup === index ? Color.White : Color.Black)
              .borderRadius(16)
              .onClick(() => {
                this.currentGroup = index;
              })
          })
        }.padding({ left: 20, right: 20 })
      }.scrollable(ScrollDirection.Horizontal).scrollBar(BarState.Off)

      // Nodes Grid/List
      List({ space: 12 }) {
        ForEach(this.nodes, (node: ProxyNode) => {
          ListItem() {
            Row() {
              Column({ space: 4 }) {
                Text(node.name).fontSize(16).fontWeight(FontWeight.Medium)
                Text(node.type).fontSize(12).fontColor(Color.Gray)
              }.alignItems(HorizontalAlign.Start)
              
              Blank()
              
              Text(`${node.ping} ms`)
                .fontSize(12)
                .fontColor(node.ping < 100 ? Color.Green : (node.ping < 200 ? Color.Orange : Color.Red))
            }
            .width('90%')
            .padding(16)
            .backgroundColor(Color.White)
            .borderRadius(12)
            .shadow({ radius: 3, color: '#e0e0e0', offsetY: 1 })
          }
        })
      }
      .width('100%')
      .alignListItem(ListItemAlign.Center)
      .margin({ top: 16 })
      .padding({ bottom: 100 })
    }
    .width('100%')
    .height('100%')
    .backgroundColor('#f5f5f5')
  }
}
