RATES = {
    'economy': 10,
    'premium': 18,
    'suv': 25
}

SURGE_HOURS = range(17, 21)   
SURGE_MULTIPLIER = 1.5
MIN_DISTANCE = 0.5            
MAX_DISTANCE = 1000           

def calculate_fare(distance, vehicle_type, hour):

    if not isinstance(distance, (int, float)):
        raise ValueError("Distance should be a number.")

    if distance <= 0:
        raise ValueError("Distance must be greater than zero.")

    if distance > MAX_DISTANCE:
        raise ValueError("That distance looks unrealistic.")

    if not isinstance(hour, int) or not (0 <= hour <= 23):
        raise ValueError("Please enter a valid hour (0–23).")

    if not vehicle_type or not vehicle_type.strip():
        raise ValueError("Vehicle type cannot be empty.")

    vehicle_type = vehicle_type.strip().lower()

    if vehicle_type not in RATES:
        raise ValueError("Sorry, this vehicle type is not available.")

    chargeable_distance = max(distance, MIN_DISTANCE)
    base_fare = chargeable_distance * RATES[vehicle_type]

    if hour in SURGE_HOURS:
        final_fare = base_fare * SURGE_MULTIPLIER
        surge_applied = True
    else:
        final_fare = base_fare
        surge_applied = False

    return round(final_fare, 2), surge_applied, chargeable_distance


def print_receipt(distance, vehicle, hour, fare, surge, billed_km):
    vehicle_name = "SUV" if vehicle.lower() == 'suv' else vehicle.capitalize()
    print("\n" + "="*40)
    print("          CITYCAB RIDE RECEIPT ")
    print("="*40)
    print(f" Distance entered : {distance} km")
    print(f" Charged distance : {billed_km} km")
    print(f" Vehicle          : {vehicle_name}")
    print(f" Rate per km      : ₹{RATES[vehicle.lower()]}")
    print(f" Time of travel   : {hour:02d}:00 hrs")

    if surge:
        print(f" Surge pricing    : Applied ({SURGE_MULTIPLIER}x)")
    else:
        print(" Surge pricing    : Not applied")

    print("-"*40)
    print(f" Total Fare       : ₹{fare}")
    print("="*40 + "\n")


# ---- Input ----
def get_user_input():
    

    while True:
        try:
            distance = float(input("Enter the distance in kilometers : ").strip())
            if distance <= 0:
                print("Distance must be greater than zero.")
                continue
            if distance > MAX_DISTANCE:
                print(f"Distance cannot be greater than {MAX_DISTANCE} km") 
                continue
            break
        except ValueError:
            print("Please enter a valid number for the distance.")

    while True:
        vehicle = input("Enter Vehicle type? (Economy, Premium, or SUV): ").strip()
        if vehicle.lower() in RATES:
            break
        print("Sorry, we only offer Economy, Premium, or SUV. ")

    while True:
        try:
            hour = int(input("At what hour are you traveling? ").strip())
            if 0 <= hour <= 23:
                break
            print("Please enter an hour between 0 and 23.")
        except ValueError:
            print("Please enter a whole number for the hour.")

    return distance, vehicle, hour


# ---- Main ----
def main():
    print("Welcome to CityCab! Let's calculate ride fare. ")

    try:
        distance, vehicle, hour = get_user_input()

        fare, surge, billed_km = calculate_fare(distance, vehicle, hour)

        print_receipt(distance, vehicle, hour, fare, surge, billed_km)

    except ValueError as err:
        print(f"\n {err}")

    except Exception:
        print("\n Something went wrong. Please try again.")


if __name__ == "__main__":
    main()