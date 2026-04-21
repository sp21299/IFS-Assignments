import rsa

# generate keys
public_key, private_key = rsa.newkeys(512)

# take input
msg = input("Enter message: ")

# convert to bytes
msg_bytes = msg.encode()

# encrypt
enc_msg = rsa.encrypt(msg_bytes, public_key)
print("\nEncrypted message:", enc_msg)

# decrypt
dec_msg = rsa.decrypt(enc_msg, private_key)
print("Decrypted message:", dec_msg.decode())