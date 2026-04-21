import hashlib

filename = input("Enter file name: ")

h = hashlib.sha256()

try:
    with open(filename, "rb") as f:
        while True:
            chunk = f.read(1024)
            if not chunk:
                break
            h.update(chunk)

    print("\nFile Hash:", h.hexdigest())
 
except:
    print("File not found!")