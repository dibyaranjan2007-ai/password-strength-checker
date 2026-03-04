class Player:
    def __init__(self):
        # Core stats
        self.gpa = 6.5
        self.skills = 10
        self.mental = 70
        self.energy = 100
        self.social = 50
        self.internship_score = 0

    def display_status(self):
        print("\n------ CURRENT STATUS ------")
        print(f"GPA: {self.gpa:.2f}")
        print(f"Skills: {self.skills}")
        print(f"Mental Health: {self.mental}")
        print(f"Energy: {self.energy}")
        print(f"Social Life: {self.social}")
        print(f"Internship Score: {self.internship_score}")
        print("----------------------------\n")

    def update_stat(self, stat_name, value):
        """
        Safely update any stat while keeping boundaries.
        """
        if hasattr(self, stat_name):
            current_value = getattr(self, stat_name)
            new_value = current_value + value

            # Boundaries to prevent broken stats
            if stat_name == "gpa":
                new_value = max(0, min(new_value, 10))
            else:
                new_value = max(0, min(new_value, 100))

            setattr(self, stat_name, new_value)
        else:
            print("Invalid stat name.")