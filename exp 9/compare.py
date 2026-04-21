import hashlib

m1 = input("Enter first message: ")
m2 = input("Enter second message: ")

h1 = hashlib.sha256(m1.encode()).hexdigest()
h2 = hashlib.sha256(m2.encode()).hexdigest()

print("\nHash 1:", h1)
print("Hash 2:", h2)

if h1 == h2:
    print("Both hashes are same")
else:
    print("Hashes are different")