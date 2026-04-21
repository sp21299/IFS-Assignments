import rsa

# generate keys
public_key, private_key = rsa.newkeys(512)

# take message
msg = input("Enter message: ").encode()

# create signature
signature = rsa.sign(msg, private_key, 'SHA-256')

# save public key (to share with receiver)
with open("public.pem", "wb") as f:
    f.write(public_key.save_pkcs1())

# save message
with open("message.txt", "wb") as f:
    f.write(msg)

# save signature
with open("signature.sig", "wb") as f:
    f.write(signature)

print("\nMessage and signature sent successfully!")