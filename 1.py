import pymongo
client = pymongo.MongoClient("mongodb://localhost:27017/")
db = client["cricket_team"]
players_collection = db["players"]
def add_player():
    while True:
        name = input("Enter player name: ")
        age = input("Enter player age: ")
        country = input("Enter player country: ")
        centuries = input("Enter number of centuries: ")
        wickets = input("Enter number of wickets: ")
        total_runs = input("Enter total runs scored: ")

        if not name or not age.isdigit() or not centuries.isdigit() or not wickets.isdigit() or not total_runs.isdigit():
            print("Invalid input. Please enter correct information.")
            continue
        player = {
            "name": name,
            "age": age,
            "country": country,
            "centuries": centuries,
            "wickets": wickets,
            "total_runs": total_runs
        }
        players_collection.insert_one(player)
        print("Player added successfully!")
        break

def display_players():
    print("Players in the team:")
    for player in players_collection.find():
        print(player)

def update_player():
    player_name = input("Enter the name of the player to update: ")
    new_country = input("Enter the new country for the player: ")
    players_collection.update_one({"name": player_name}, {"$set": {"country": new_country}})
    print("Player information updated successfully!")

def delete_player():
    player_name = input("Enter the name of the player to delete: ")
    players_collection.delete_one({"name": player_name})
    print("Player deleted successfully!")

def group_players_by_name_and_country():
    pipeline = [
        {"$group": {"_id": {"name": "$name", "country": "$country"}}},
        {"$project": {"_id": 0, "name": "$_id.name", "country": "$_id.country"}}
    ]
    
    result = list(players_collection.aggregate(pipeline))
    
    if result:
        print("Players grouped by name and country:")
        for player in result:
            print(f"Name: {player['name']}, Country: {player['country']}")
    else:
        print("No players found.")

def sort_players_by_runs():
    pipeline = [{"$sort": {"total_runs": 1}}]
    result = list(players_collection.aggregate(pipeline))
    
    if result:
        print("Players sorted in ascending order of their runs:")
        for player in result:
            print(f"Name: {player['name']}, Runs: {player['total_runs']}")
    else:
        print("No player data found.")
 
def main():
    while True:
        print("\nCricket Team Management System")
        print("1. Add Player")
        print("2. Display Players")
        print("3. Update Player Country Information")
        print("4. Delete Player")
        print("5. Group Players by Name and COuntry")
        print("6. Sort in Ascending order of their runs")
        print("0. Exit")
        
        choice = input("Enter your choice: ")
        
        if choice == "1":
            add_player()
        elif choice == "2":
            display_players()
        elif choice == "3":
            update_player()
        elif choice == "4":
            delete_player()
        elif choice == "5":
            group_players_by_name_and_country()
        elif choice == "6":
            sort_players_by_runs()
        elif choice == "0":
            break
        else:
            print("Invalid choice. Please try again.")

if __name__ == "__main__":
    main()