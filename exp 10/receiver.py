import rsa

# load public key
with open("public.pem", "rb") as f:
    public_key = rsa.PublicKey.load_pkcs1(f.read())

# load message
with open("message.txt", "rb") as f:
    msg = f.read()

# load signature
with open("signature.sig", "rb") as f:
    signature = f.read()

# verify
try:
    rsa.verify(msg, signature, public_key)
    print("Signature Verified Successfully")
except:
    print("Verification Failed")