# stove.py
# Базовий клас "Плитка для приготування їжі"

class Stove:
    def __init__(self, name, power, burners, brand):
        """
        Ініціалізація базових характеристик плитки.
        :param name: Назва моделі
        :param power: Потужність (кВт)
        :param burners: Кількість конфорок
        :param brand: Виробник
        """
        self.name = name
        self.power = power
        self.burners = burners
        self.brand = brand

    def show_info(self):
        """Вивести основну інформацію про плитку"""
        print(f"Назва: {self.name}")
        print(f"Потужність: {self.power} кВт")
        print(f"Кількість конфорок: {self.burners}")
        print(f"Виробник: {self.brand}")

    def calculate_energy_usage(self, hours):
        """
        Обчислити спожиту енергію за задану кількість годин.
        :param hours: тривалість роботи (год)
        """
        energy = self.power * hours
        print(f"Спожито енергії за {hours} год: {energy} кВт·год")
        return energy

    def turn_on(self):
        """Увімкнення плитки"""
        print(f"{self.name} увімкнена. Починається нагрів...")

    def turn_off(self):
        """Вимкнення плитки"""
        print(f"{self.name} вимкнена.")
