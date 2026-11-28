num = int(input("Enter a number to check if it's prime: "))
if num > 1:
    for i in range(2, int(num**0.5) + 1):
        if (num % i) == 0:
            print(num, "is not a prime number")
            break
            
    else:
        print(num, "is a prime numbmer")

