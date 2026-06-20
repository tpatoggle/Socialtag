from PIL import Image, ImageDraw
import pathlib

ICONS_DIR = pathlib.Path("src/main/resources/assets/socialtag/textures/icons")
ICONS_DIR.mkdir(parents=True, exist_ok=True)

PLATFORMS = {
	"tiktok": ((0, 0, 0), "T"),
	"youtube": ((255, 0, 0), "Y"),
	"twitch": ((145, 71, 255), "T"),
	"discord": ((88, 101, 242), "D"),
	"twitter": ((29, 155, 240), "X"),
}

SIZE = 16

for name, (colour, letter) in PLATFORMS.items():
	img = Image.new("RGBA", (SIZE, SIZE), (*colour, 255))
	draw = ImageDraw.Draw(img)
	draw.text((5, 4), letter, fill=(255, 255, 255, 255))
	path = ICONS_DIR / f"{name}.png"
	img.save(path)
	print(f"  ✔  {path}")

print("\nDone. Replace placeholders with real icons before shipping.")
