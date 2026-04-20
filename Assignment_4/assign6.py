# Write a simple program which loops over a list of user data 
# (tuples containing a username, email and age) and 
# adds each user to a directory if the user is at least 16 years old.
# You do not need to store the age.
# Write a simple exception hierarchy which defines a different exception for each of these error conditions: 
# ● the username is not unique 
# ● the age is not a positive integer
# ● the user is under 16 
# ● the email address is not valid (a simple check for a username, the @ symbol and a domain name is sufficient) 
# Raise these exceptions in your program where appropriate. Whenever an exception occurs,
# your program should move onto the next set of data in the list. 
# Print a different error message for each different kind of exception. 

class UserError (Exception):
          """Base class for user related exception"""
          pass
class UserNameNotUnique(UserError):
          pass
class invalideAge(UserError):
          pass
class underAge(UserError):
          pass
class invalidemail(UserError):
          pass

def validation_function(username,age,email,directory):
          if username in directory:
                    raise UserNameNotUnique("UserName is already exits in the directoey")
          if not isinstance(age,int) or age<=0 :
                    raise invalideAge("The age is invalid for the user ")
          if age<16 :
                    raise underAge("Your age is not  16+ , so you cannot be added in the directory ")
          if "@" not in email or "." not in email.split("@")[-1]:
                    raise invalidemail("Invalid email format.")
          directory[username]=email



# main programme
          
users = [
           ("alice", "alice@example.com", 20),
           ("bob", "bobexample.com", 25),
           ("charlie", "charlie@example.com", 15),
           ("alice", "alice2@example.com", 30),
           ("david", "david@example.com", -5),
           ("eva", "eva@example.com", 18)
          ]
 

directory = {}

for user in users:
    username, email, age = user
    
    try:
        validation_function(username, age,email, directory)
        print(f"User '{username}' added successfully.")
    
    except UserNameNotUnique as e:
        print(f"Error (Duplicate Username): {e}")
    
    except invalideAge as e:
        print(f"Error (Invalid Age): {e}")
    
    except underAge as e:
        print(f"Error (Underage): {e}")
    
    except invalidemail as e:
        print(f"Error (Invalid Email): {e}")

print("\nFinal Directory:")
print(directory)