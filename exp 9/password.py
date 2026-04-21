import hashlib
import os

password = input("Enter password: ")

# generate random salt
salt = os.urandom(16)

final_pass = password + salt

hash_pass = hashlib.sha256(final_pass.encode()).hexdigest()

print("\nEncrypted Password:", hash_pass)