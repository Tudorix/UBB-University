from scipy.stats import hypergeom, geom

N = int(input("Numarul de pasi : "))

pb_castigator = 0
for k in range(3,7):
    pb_castigator += hypergeom.pmf(k,49,6,6)

nr_bilete_necastigatoare = geom.rvs(p=pb_castigator,size=N) - 1
print(nr_bilete_necastigatoare)

peste10 = 0
for v in nr_bilete_necastigatoare:
    if v >= 10 : peste10 += 1
    
print(peste10 / N)

print(1 - geom.cdf(10,pb_castigator))

