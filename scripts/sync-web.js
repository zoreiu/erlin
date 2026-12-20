const fs = require("fs");
const path = require("path");

const root = path.resolve(__dirname, "..");
const webDir = path.join(root, "www");
const excluded = new Set([
  ".git",
  ".github",
  "android",
  "node_modules",
  "scripts",
  "www",
  ".gitignore",
  "package.json",
  "package-lock.json",
  "capacitor.config.json",
  "README.md",
  "LICENSE",
]);

fs.rmSync(webDir, { recursive: true, force: true });
fs.mkdirSync(webDir, { recursive: true });

for (const entry of fs.readdirSync(root, { withFileTypes: true })) {
  if (excluded.has(entry.name)) continue;
  fs.cpSync(
    path.join(root, entry.name),
    path.join(webDir, entry.name),
    { recursive: true, dereference: true }
  );
}

console.log("Synced web assets to www/");
