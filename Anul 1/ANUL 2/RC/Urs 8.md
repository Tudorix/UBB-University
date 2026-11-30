# Recap Curs 7
```
192.168.1.x
---------  -> Primiii 3 octeti - definesc reteaua
```
Adresa deviceului e det de ultimul octet

Network Mask: Doar biti 1 la inceput, si biti zero numa la final (not. /24)
==NetMask : 255.255.255.0==

192.168.1.0 -> Adresa Retelei
192.168.1.255 -> Adresa Broadcast - pt. comunicarea cu toate deviceurile
___ 

Clasa de adrese : Interval continuu de adrese
Clasele trebuie sa fie puteri ale lui 2

172.30.x.y -> 172.30.255.255
Mask : 255.255.0.0 = /16

172.30.0.0/16 SAU 255.255.0.0

____ 
10.x.y.z/8
/255.0.0.0
___ 
## Clase
### A:
INADDR_ANY = 0.0.0.0 -> Orice Adresa IP
Forma : 0.x.y.z
0.0.0.0 -> 127.255.255.255 -> Clase de tip A

==🟢Prima clasa : 0.0.0.0 -> 0.255.255.255 = 0.0.0.0/8==
Apoi: 1.0.0.0/8; 2.0.0.0/8 ... 127.0.0.0/8

=> 128 de clase de tip A = Clase cu netmask /8

Clasa 0.0.0.0/8 -> Indisponibil -> rezervat pentru INADDR_ANY
Clasa 127.0.0.0/8 -> Indisponibil -> sunt disponibile DOAR in localhost

Clase de timp A: 0X XX XX XX (biti) -> primul bit e zero pt tote clasele de tip A

### B:
Clase de tip B
/16 = /255.255.0.0

Sunt adrese de IP ce au: 10 XX XX XX .x.y.z
					 -----------------    -> Primul octet
Au primi biti mereu 10 pe primul octet

Prima clasa : 128.0.0.0 ... 128.0.255.255
```
128.0.0.0/16
128.1.0.0/16
...
191.255.0.0/16

64 * 256 - clase posibile de tip B
```

### C
Au pe primul octet 11 0X XX XX
192.0.0.0 ... 223.255.255.255

Clase cu netmask /24 = 255.255.255.0
```
192.0.0.0 ... 192.0.0.255
192.0.1.0 ... 192.0.1.255
...
223.255.255.0 ... 223.255.255.255

32*256*256

```

### D
Primul Octet: 11 10 XX XX

224.x.y.z
234.x.y.z

Nu se prea folosesc clasele D -> Rezervat pt trafic Multicast

### E
Primul Octet: 11 11 0X XX

Clase experimentale: 240.x.y.z ... 247.x.y.z

O clasa de tip A poate fi impartita in 256 de clase de tip B si in 2^16 clase de tip C

==🔵0.0.0.0/0 -> tot spatiul de adrese==

___ 
(Ora 2)

se scoala?

Se pot face net masks si care sunt: /25 -> 255.255.255.128
### Subclase
Impartin o clasa de 256 de adrese in 2 subclase de 128 de adrese ->
Fiecare subclasa va avea propria adresa de retea si de broadcast

/32 pentru o singura adresa