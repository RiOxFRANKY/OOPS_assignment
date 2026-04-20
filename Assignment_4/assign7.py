import os

def findfiles(directory):
          for entry in os.listdir(directory):
                    path=os.path.join(directory,entry)
                    
                    if os.path.isdir(path):
                              yield from findfiles(path)
                    else:
                              yield path 

directory= input("Enter the file path")

if not os.path.exists(directory):
          print("The specified path does not exists")
elif not os.path.isdir(directory):
          print("This is not a directory")
else:
          print("\n Files found\n")
          for file_paths in findfiles(directory):
                    print(file_paths)

