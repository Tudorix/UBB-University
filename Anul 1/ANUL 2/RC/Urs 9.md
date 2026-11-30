# Agregare
```
193.231.20.0/24 - .0 -> .255
193.231.21.0/24 - .0 -> .255
```

Prin agregare:
```
193.231.20.0
...
193.231.21.255

=> /23 sau 255.255.254.0
```

==🔴!! O clasa trebuie sa inceapa la o adresa care e MULTIPLU a dimenisunii clasei !!==

```
[100.190.59.160 ... 200.201.202.203]

=> Reuniune de calse de 4
=> cea mai mare calsa de la 100.190.59.160 e de 32 = /27

=> 100.190.59.192 => clasa de 64 = /26

=> 100.190.60.0 => clasa de 1024 = /22 | 255.255.252.0

=> 100.190.64.0 => clasa de 2^14 = /18 | 255.255.192.0

=> 100.190.128.0 => jumate de clasa B | /17 | 255.255.128.0

=> 100.191.0.0 => clasa de /16

=> 100.192.0.0 => sfert de clasa A | 64 * 2^16 = 2^22
					/10 | 255.192.0.0
					
=> 101.0.0.0 => /8

=> 102.0.0.0 => /7

=> 104.0.0.0 => 8 clase A | /5 | 248.0.0.0

=> 112.0.0.0 => 16 clase A | /4 | 240.0.0.0

=> 128.0.0.0 => jumate clasa A , ! dar trebuie sa ne oprim la a doua adresa 
	=> /2 => 64 de clase A | 192.0.0.0(netmask)
	
=> 192.0.0.0 => 8 clase A | /5 | 248.0.0.0

=> 200.0.0.0 => /9 -> 255.128.0.0

=> 200.128.0.0 => /10

=> 200.192.0.0 => 8 clase B /13 | 255.248.0.0
=> 200.200.0.0 => /16

=> 200.201.0.0 => /17
=> 200.201.128 => /18
=> 200.201.192.0 => /21 8 clase C => 2^3 * 2 ^ 8 = 2 ^ 11 => 32 - 11 = 21

=> 200.201.200.0 => /23

=> 200.201.202.0/25
=> 200.201.202.128/26
=> 200.201.202.192/29
=> 200.201.202.200/30
```

Cand trimiti un pachet printr un router, la headeru de la data link pe MAC destrintie pui MACul routerului












