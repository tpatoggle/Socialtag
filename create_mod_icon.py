from PIL import Image, ImageDraw
import pathlib

pathlib.Path("src/main/resources/assets/socialtag").mkdir(parents=True, exist_ok=True)
img = Image.new("RGBA", (128, 128), (30, 30, 46, 255))
draw = ImageDraw.Draw(img)
draw.rectangle([10, 10, 118, 118], outline=(140, 180, 255, 255), width=4)
draw.text((40, 50), "ST", fill=(255, 255, 255, 255))
img.save("src/main/resources/assets/socialtag/icon.png")
print("✔ icon.png created")
