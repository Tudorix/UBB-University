from scipy.stats import bernoulli, binom
from matplotlib.pyplot import bar, show, hist, grid, legend, xticks


def simul(p,N):
    # p - probabilitatea de success
    # N - nr de valori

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
        
    return poz



def main():
    p = float(input("Probabilitatea de success: "))
    N = int(input("Numarul de pasi : "))
    n = int(input("n = "))
    final = []
    for i in range(1000):
        final.append(simul(p,N)[-1]%n)
        
    bin_edges=[k-0.5 for k in range(n + 1)]
    hist(final,bin_edges,density = True, rwidth = 0.9, color = 'green', edgecolor = 'black',
        alpha = 0.5, label = 'frecvente relative')
    
    valori = range(n)
    prob_teoretic = [0] * n
    for k in range(N + 1):
        prob_teoretic[(2*k - N)%n] += binom.pmf(k,N,p)
        
    bar(valori, prob_teoretic,
    width=0.85, color='blue', edgecolor='black',
    alpha=0.6, label='probabilitati')
    show()
    
main()