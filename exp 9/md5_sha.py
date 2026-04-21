import hashlib

msg = input("Enter message: ")

# converting string to bytes
data = msg.encode()

md5_hash = hashlib.md5(data).hexdigest()
sha256_hash = hashlib.sha256(data).hexdigest()

print("\nMD5 Hash:", md5_hash)
print("SHA-256 Hash:", sha256_hash)