# gas_stove.py
# Похідний клас "Газова плитка"

from .stove import Stove

class GasStove(Stove):
    def __init__(self, name, power, burners, brand, gas_type, gas_consumption):
        """
        Ініціалізація газової плитки.
        :param gas_type: Тип газу (природний, пропан-бутан тощо)
        :param gas_consumption: Витрати газу (м³/год)
        """
        super().__init__(name, power, burners, brand)
        self.gas_type = gas_type
        self.gas_consumption = gas_consumption

    def show_info(self):
        """Розширене виведення інформації про газову плитку"""
        super().show_info()
        print(f"Тип газу: {self.gas_type}")
        print(f"Витрати газу: {self.gas_consumption} м³/год")

    def calculate_gas_usage(self, hours):
        """Обчислити витрати газу за певний час"""
        used_gas = self.gas_consumption * hours
        print(f"Витрачено газу за {hours} год: {used_gas} м³")
        return used_gas

    def turn_on(self):
        """Перевизначений метод — увімкнення газової плитки"""
        print(f"{self.name} (газова) запалює пальник...")
        print("Полум’я стабільне. Готова до роботи!")
