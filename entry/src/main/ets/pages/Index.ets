import { Dashboard } from './Dashboard';
import { Profiles } from './Profiles';
import { Proxies } from './Proxies';
import { Logs } from './Logs';
import { Settings } from './Settings';
import { ProfileEditor } from './ProfileEditor';

@Entry
@Component
struct Index {
  @Provide('navPathStack') pageStack: NavPathStack = new NavPathStack();
  @State currentIndex: number = 0;
  private tabsController: TabsController = new TabsController();

  @Builder TabBuilder(title: string, targetIndex: number, iconName: string) {
    Column() {
      // Typically an image/icon would be here, simulating with Text for scaffold
      Text(iconName)
        .fontSize(20)
        .fontColor(this.currentIndex === targetIndex ? '#1698CE' : '#6B6B6B')
      Text(title)
        .fontColor(this.currentIndex === targetIndex ? '#1698CE' : '#6B6B6B')
        .fontSize(12)
        .fontWeight(this.currentIndex === targetIndex ? 500 : 400)
    }
    .width('100%')
    .height(56)
    .justifyContent(FlexAlign.Center)
    .onClick(() => {
      this.currentIndex = targetIndex;
      this.tabsController.changeIndex(this.currentIndex);
    })
  }

  @Builder PagesMap(name: string) {
    if (name === "ProfileEditor") {
      ProfileEditor()
    }
  }

  build() {
    Navigation(this.pageStack) {
      Tabs({ barPosition: BarPosition.End, controller: this.tabsController }) {
        TabContent() { Dashboard() }.tabBar(this.TabBuilder('Dashboard', 0, '🏠'))
        TabContent() { Proxies() }.tabBar(this.TabBuilder('Proxies', 1, '🌐'))
        TabContent() { Profiles() }.tabBar(this.TabBuilder('Profiles', 2, '📄'))
        TabContent() { Logs() }.tabBar(this.TabBuilder('Logs', 3, '📋'))
        TabContent() { Settings() }.tabBar(this.TabBuilder('Settings', 4, '⚙️'))
      }
      .vertical(false)
      .barHeight(60)
      .scrollable(false)
      .onChange((index: number) => {
        this.currentIndex = index;
      })
      .backgroundColor('#f5f5f5')
    }
    .navDestination(this.PagesMap)
    .hideTitleBar(true)
    .hideNavBar(true) // We hide the native Nav bar because we use Tabs
    .mode(NavigationMode.Stack)
  }
}
