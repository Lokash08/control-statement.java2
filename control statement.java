1. ATM PIN Retry System
correct_pin = "1234"
pin = ""

while pin != correct_pin:
    pin = input("Enter ATM PIN: ")
    if pin != correct_pin:
        print("Incorrect PIN. Try again.")
print("PIN accepted")

print("----------------------")

2. Password Validation Loop
password = ""

while len(password) < 8:
    password = input("Enter password: ")
    if len(password) < 8:
        print("Password too short")
print("Password accepted")

print("----------------------")

3. Menu-Driven Program
choice = 0

while True:
    print("\nMenu")
    print("1. Add")
    print("2. Sub")
    print("3. Exit")

    choice = int(input("Enter choice: "))

    if choice == 1:
        a = int(input("Enter first number: "))
        b = int(input("Enter second number: "))
        print("Sum =", a + b)

    elif choice == 2:
        a = int(input("Enter first number: "))
        b = int(input("Enter second number: "))
        print("Difference =", a - b)

    elif choice == 3:
        print("Exiting menu")
        break

    else:
        print("Invalid choice")

print("----------------------")
4. Read Input Until User Says "No"
while True:
    choice = input("Do you want to continue? (y/n): ")
    if choice.lower() != 'y':
        break

print("Stopped by user")

print("----------------------")
 5. Validate Mobile Number Length (run at least once)
while True:
    mobile = input("Enter 10-digit mobile number: ")
    if len(mobile) == 10 and mobile.isdigit():
        print("Valid mobile number")
        break
    else:
        print("Invalid mobile number. Try again.")
