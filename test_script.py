# -*- coding: utf-8 -*-

# 1. 导入所有需要的 MonkeyRunner 模块
from com.android.monkeyrunner import MonkeyRunner, MonkeyDevice, MonkeyImage

# 2. 连接到当前设备或模拟器
print("Waiting for device connection...")
device = MonkeyRunner.waitForConnection()

if not device:
    print("Connection failed, exiting.")
else:
    print("Device connected successfully!")

    # 定义应用的包名和主Activity
    package = 'com.example.myapp'
    activity = '.MainActivity'
    runComponent = package + '/' + activity

    # 3. 启动指定的Activity
    print("Starting activity: " + runComponent)
    device.startActivity(component=runComponent)

    # 4. 等待3秒，让应用完全加载
    print("Waiting for 3 seconds...")
    MonkeyRunner.sleep(3.0)

    # 5. 点击屏幕中央 (基于坐标)
    print("Clicking on screen at (540, 1280)...")
    device.touch(540, 1280, MonkeyDevice.DOWN_AND_UP)

    # 6. 等待2秒，看点击后的效果
    print("Waiting for 2 seconds...")
    MonkeyRunner.sleep(2.0)

    # 7. 截屏
    print("Taking a screenshot...")
    result_image = device.takeSnapshot()

    # 8. 将截图保存到电脑
    result_image.writeToFile('./result_screenshot.png', 'png')
    print("Screenshot saved to ./result_screenshot.png")

print("Test finished.")
