const express = require('express');
const bodyParser = require('body-parser');
const Database = require('better-sqlite3');

const db = new Database('fittrack.db');
// simple schema
db.prepare(`CREATE TABLE IF NOT EXISTS activities (
    id TEXT PRIMARY KEY, userId TEXT, type TEXT, duration INTEGER, calories INTEGER, timestamp INTEGER
)`).run();

const app = express();
app.use(bodyParser.json());

app.get('/activities', (req, res) => {
    const stmt = db.prepare('SELECT * FROM activities ORDER BY timestamp DESC');
    const rows = stmt.all();
    res.json(rows);
});

app.post('/activity', (req, res) => {
    const a = req.body;
    const stmt = db.prepare('INSERT INTO activities (id,userId,type,duration,calories,timestamp) VALUES (?,?,?,?,?,?)');
    try {
        stmt.run(a.id, a.userId, a.type, a.duration, a.calories, a.timestamp);
        res.status(201).json({ok:true});
    } catch (e) {
        res.status(500).json({error: e.message});
    }
});

app.listen(process.env.PORT || 3000, ()=> console.log('API running'));
module.exports = app;
