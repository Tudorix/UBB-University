from scipy.stats import bernoulli, binom
from matplotlib.pyplot import bar, show, hist, grid, legend, xticks

# p - probabilitatea de success
# N - nr de valori

p = float(input("Probabilitatea de success: "))
N = int(input("Numarul de pasi : "))

# Gen lista initiala
valori = bernoulli.rvs(p=p,size = N)


# Normalizam cu -1, 1
norm = []
for v in valori:
    norm.append(2 * int(v) - 1)
    
# Calculam pozitiile
poz = [0]
cr = 0
for n in norm:
    cr += int(n)
    poz.append(cr)
    
print(poz)

