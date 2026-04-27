# CloudMusic Lite（前后端分离）

一个简易版仿网易云音乐 Android 项目，包含：

- `backend/`：Node.js + Express 模拟后端 API
- `app/`：Android Kotlin 客户端（MVP 简化实现 + MediaPlayer）

## 1. 启动后端

```bash
cd backend
npm install
npm start
```

默认运行在 `http://localhost:3000`。

## 2. 启动 Android

方式 A（推荐）：

1. 用 Android Studio 打开项目根目录 `CloudMusic`
2. 等待 Gradle 同步
3. 启动模拟器（Android 8.0+）
4. 运行 `app`

方式 B（仅导入 `app`）：

1. 用 Android Studio 打开目录 `CloudMusic/app`
2. 等待 Gradle 同步
3. 直接运行当前工程（单模块）

> 客户端默认请求 `http://10.0.2.2:3000/`（Android 模拟器访问宿主机地址）。

## 3. 已实现功能

- 底部四大导航：首页 / 歌单 / 播放 / 我的
- 全局迷你播放条（歌曲名 + 播放暂停）
- 首页：每日推荐、搜索（歌曲名/歌手）
- 长按歌曲收藏到「我喜欢的音乐」（SharedPreferences）
- 播放页：上一曲/播放暂停/下一曲、进度条拖动、音量联动
- 我的页：本地 MP3 扫描、收藏数量、版本信息
- 后端 API：推荐、搜索、歌单、版本接口

## 4. 后续可扩展

- 歌单详情页与批量播放
- 后台播放通知栏控制
- Runtime 权限申请与适配
- 播放模式（列表循环 / 单曲循环）UI 切换
