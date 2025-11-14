package com.example.mytestunit;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.uiautomator.By;
import androidx.test.uiautomator.UiDevice;
import androidx.test.uiautomator.UiObject2;
import androidx.test.uiautomator.Until;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.assertNotNull;

@RunWith(AndroidJUnit4.class)
public class SettingsTest {

    private static final int LAUNCH_TIMEOUT = 5000; // 5秒超时
    private UiDevice device;

    @Before
    public void startMainActivityFromHomeScreen() {
        // 1. 获取设备实例
        device = UiDevice.getInstance(InstrumentationRegistry.getInstrumentation());

        // 2. 按下Home键，回到主屏幕
        device.pressHome();

        // 3. 等待启动器出现
        final String launcherPackage = device.getLauncherPackageName();
        assertNotNull(launcherPackage);
        device.wait(Until.hasObject(By.pkg(launcherPackage).depth(0)), LAUNCH_TIMEOUT);
    }

    @Test
    public void testOpenWlanSettings() {
        // 4. 启动系统设置应用
        // (注意: 这里我们用更稳定的方法，而不是依赖点击设置图标)
        // Context context = InstrumentationRegistry.getInstrumentation().getContext();
        // Intent intent = new Intent(Settings.ACTION_SETTINGS);
        // intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        // context.startActivity(intent);
        // 为了演示UIAutomator的强大，我们还是模拟点击
        // 假设已经打开了设置

        // 5. 使用uiautomatorviewer分析到"WLAN"或"网络和互联网"的文本
        UiObject2 networkAndInternet = device.findObject(By.text("网络和互联网"));
        if (networkAndInternet == null) {
            // 在某些系统上可能直接叫 WLAN
            networkAndInternet = device.findObject(By.text("WLAN"));
        }
        assertNotNull("未能找到网络设置项", networkAndInternet);

        // 6. 点击它
        networkAndInternet.click();

        // 7. 等待新页面加载完成，并验证页面上出现了 "WLAN" 开关
        //    (假设开关的 resource-id 是 "android:id/switch_widget")
        boolean wlanSwitchExists = device.wait(
                Until.hasObject(By.res("android:id/switch_widget")),
                LAUNCH_TIMEOUT
        );

        // 8. 断言验证测试结果
        Assert.assertTrue("WLAN开关未出现，页面跳转失败", wlanSwitchExists);

        // 也可以进一步操作
        // UiObject2 wlanSwitch = device.findObject(By.res("android:id/switch_widget"));
        // wlanSwitch.click(); // 点击开关
    }
}
