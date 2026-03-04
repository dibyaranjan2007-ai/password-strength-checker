from player import Player

def show_menu():
    print("Choose your action:")
    print("1. Study")
    print("2. Build Project")
    print("3. Gym")
    print("4. Talk to Crush")
    print("5. Scroll Instagram")
    print("6. Sleep")

def main():
    player = Player()
    day = 1

    while day <= 5:
        print(f"\n===== Day {day} =====")
        player.display_status()
        show_menu()

        choice = input("Enter your choice (1-6): ")

        if choice == "1":
            print("You studied today.")
            player.update_stat("gpa", 0.1)

        elif choice == "2":
            print("You worked on a project.")
            player.update_stat("skills", 5)

        elif choice == "3":
            print("Gym done 💪")
            player.update_stat("mental", 5)

        elif choice == "4":
            print("You talked to your crush 😏")

        elif choice == "5":
            print("You scrolled Instagram...")

        elif choice == "6":
            print("You slept well 😴")

        else:
            print("Invalid choice")

        day += 1


if __name__ == "__main__":
    main()