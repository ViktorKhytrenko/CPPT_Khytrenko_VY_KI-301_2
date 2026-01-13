from math import tan
import struct

def solution(filenameResultTxt, filenameResultBin):
    try:
        x = float(input("Ця програма обчислює y = ctg(8x) / x\nВведіть x: "))

        if x == 0:
            print("Помилка: x не може дорівнювати 0 (ділення на нуль).")
            return

        y = (1 / tan(8 * x)) / x

        with open(filenameResultTxt, "a",) as file:
            file.write(f"Результат функції y=ctg(8x)/x при x={x} дорівнює {y}\n")

        with open(filenameResultBin, "ab") as file:
            file.write(struct.pack("f", y))

        print(f"Результат успішно збережено у файли {filenameResultTxt} та {filenameResultBin}")

    except Exception as e:
        print(f"Виникла помилка: {e}")


def read_txt(filename):
    try:
        with open(filename, "r", encoding="utf-8") as file:
            return file.read()
    except FileNotFoundError:
        return "Файл не знайдено."


def read_binary(filename):
    print(f"\nВміст двійкового файлу {filename}:")
    try:
        with open(filename, "rb") as file:
            while True:
                data = file.read(4)
                if not data or len(data) < 4:
                    break
                number = struct.unpack("f", data)[0]
                print(number)
    except FileNotFoundError:
        print("Файл не знайдено.")
