const express = require("express");
const cors = require("cors");

const app = express();
app.use(cors());
app.use(express.json());

const songs = [
  {
    id: 1,
    title: "晴天",
    artist: "周杰伦",
    duration: 269000,
    coverUrl: "https://picsum.photos/400?1",
    streamUrl: "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-1.mp3"
  },
  {
    id: 2,
    title: "稻香",
    artist: "周杰伦",
    duration: 223000,
    coverUrl: "https://picsum.photos/400?2",
    streamUrl: "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-2.mp3"
  },
  {
    id: 3,
    title: "演员",
    artist: "薛之谦",
    duration: 252000,
    coverUrl: "https://picsum.photos/400?3",
    streamUrl: "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-3.mp3"
  },
  {
    id: 4,
    title: "孤勇者",
    artist: "陈奕迅",
    duration: 256000,
    coverUrl: "https://picsum.photos/400?4",
    streamUrl: "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-4.mp3"
  },
  {
    id: 5,
    title: "光年之外",
    artist: "邓紫棋",
    duration: 235000,
    coverUrl: "https://picsum.photos/400?5",
    streamUrl: "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-5.mp3"
  }
];

const playlists = [
  { id: 100, name: "我喜欢的音乐", songs: [songs[0], songs[2]] },
  { id: 101, name: "热门流行", songs: [songs[1], songs[3], songs[4]] },
  { id: 102, name: "每日推荐", songs: songs }
];

app.get("/health", (_, res) => res.json({ ok: true }));

app.get("/api/recommend/daily", (_, res) => {
  res.json({ songs: songs.slice(0, 5) });
});

app.get("/api/playlists/hot", (_, res) => {
  res.json({
    playlists: playlists.slice(1).map((p) => ({
      id: p.id,
      name: p.name,
      coverUrl: p.songs[0]?.coverUrl || ""
    }))
  });
});

app.get("/api/playlists", (_, res) => {
  res.json({ playlists: playlists.map(({ id, name }) => ({ id, name })) });
});

app.get("/api/playlists/:id", (req, res) => {
  const playlist = playlists.find((p) => p.id === Number(req.params.id));
  if (!playlist) return res.status(404).json({ message: "playlist not found" });
  res.json(playlist);
});

app.get("/api/search", (req, res) => {
  const q = String(req.query.q || "").trim().toLowerCase();
  if (!q) return res.json({ songs: [] });
  const result = songs.filter(
    (s) => s.title.toLowerCase().includes(q) || s.artist.toLowerCase().includes(q)
  );
  res.json({ songs: result });
});

app.get("/api/user/profile", (_, res) => {
  res.json({
    avatarUrl: "https://picsum.photos/200",
    nickname: "云村用户"
  });
});

app.get("/api/settings/version", (_, res) => {
  res.json({ version: "1.0.0-lite" });
});

const port = process.env.PORT || 3000;
app.listen(port, () => {
  console.log(`CloudMusic Lite backend running at http://localhost:${port}`);
});
