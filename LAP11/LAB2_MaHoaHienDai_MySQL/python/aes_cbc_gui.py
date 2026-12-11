import base64, secrets, sys
import tkinter as tk
from tkinter import ttk, filedialog, messagebox
from cryptography.hazmat.primitives import padding
from cryptography.hazmat.primitives.ciphers import Cipher, algorithms, modes

def new_key(): return base64.b64encode(secrets.token_bytes(32)).decode()
def new_iv(): return base64.b64encode(secrets.token_bytes(16)).decode()
def crypt(text,key,iv,encrypt):
    k,v=[base64.b64decode(x,validate=True) for x in (key,iv)]
    if len(k)!=32 or len(v)!=16: raise ValueError('Key 32 bytes, IV 16 bytes')
    c=Cipher(algorithms.AES(k),modes.CBC(v))
    if encrypt:
        p=padding.PKCS7(128).padder(); data=p.update(text.encode())+p.finalize(); e=c.encryptor()
        return base64.b64encode(e.update(data)+e.finalize()).decode()
    d=c.decryptor(); data=d.update(base64.b64decode(text,validate=True))+d.finalize(); p=padding.PKCS7(128).unpadder()
    return (p.update(data)+p.finalize()).decode()
def encrypt_text(t,k,v): return crypt(t,k,v,True)
def decrypt_text(t,k,v): return crypt(t,k,v,False)
def self_test():
    k=new_key()
    for t in ['Xin chào AES-CBC','','1234567890123456','Văn bản dài tiếng Việt. '*200]:
        v=new_iv(); assert decrypt_text(encrypt_text(t,k,v),k,v)==t
    assert len(base64.b64decode(encrypt_text('abc',k,new_iv())))==16
    print('SELF-TEST OK: 4 round trips and padding')
def gui():
    r=tk.Tk(); r.title('LAB 2 - AES-256-CBC Python'); k=tk.StringVar(); v=tk.StringVar()
    a=tk.Text(r,width=65,height=6); b=tk.Text(r,width=65,height=6)
    def get(w): return w.get('1.0','end-1c')
    def settext(w,t): w.delete('1.0','end'); w.insert('1.0',t)
    def run(enc):
        try: settext(b if enc else a,crypt(get(a if enc else b),k.get(),v.get(),enc))
        except Exception as e: messagebox.showerror('Error',str(e))
    def save():
        f=filedialog.asksaveasfilename(defaultextension='.txt')
        if f:
            with open(f,'w',encoding='utf8') as h: h.write('IV='+v.get()+'\n'+get(b))
    def load():
        f=filedialog.askopenfilename()
        if f:
            try:
                with open(f,encoding='utf8') as h: iv,c=h.read().split('\n',1)
                if not iv.startswith('IV='): raise ValueError('Invalid file')
                v.set(iv[3:]);settext(b,c.strip())
            except Exception as e: messagebox.showerror('Error',str(e))
    ttk.Label(r,text='Plaintext').grid(row=0,column=0);a.grid(row=0,column=1,columnspan=2)
    for i,label,var,gen in [(1,'Key',k,new_key),(2,'IV',v,new_iv)]:
        ttk.Label(r,text=label).grid(row=i,column=0);ttk.Entry(r,textvariable=var,width=48).grid(row=i,column=1);ttk.Button(r,text='Generate '+label,command=lambda var=var,gen=gen:var.set(gen())).grid(row=i,column=2)
    ttk.Label(r,text='Ciphertext').grid(row=3,column=0);b.grid(row=3,column=1,columnspan=2)
    f=ttk.Frame(r);f.grid(row=4,column=1)
    for label,cmd in [('Encrypt',lambda:run(True)),('Decrypt',lambda:run(False)),('Save File',save),('Open File',load)]: ttk.Button(f,text=label,command=cmd).pack(side='left')
    r.mainloop()
if __name__=='__main__': self_test() if '--self-test' in sys.argv else gui()
