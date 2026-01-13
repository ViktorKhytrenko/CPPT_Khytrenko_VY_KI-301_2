# main.py
# Точка входу в програму

from Lab9.gas_stove import GasStove

def main():
    print("=== Інформація про газову плитку ===")

    # створення об’єкта похідного класу
    stove = GasStove(
        name="Bosch FlameX",
        power=3.5,
        burners=4,
        brand="Bosch",
        gas_type="Природний газ",
        gas_consumption=0.25
    )

    # демонстрація роботи методів
    stove.show_info()
    print("\n--- Робота плитки ---")
    stove.turn_on()
    stove.calculate_energy_usage(2)
    stove.calculate_gas_usage(2)
    stove.turn_off()

if __name__ == "__main__":
    main()
