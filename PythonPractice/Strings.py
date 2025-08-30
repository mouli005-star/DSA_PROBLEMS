#Everything about Strings here
college = 'National Institute of Technology'
name = 'chandra mouli'
package = 25 
work = 'banglore'
print(name.capitalize())
print(name.casefold())
print(name.center(40,'1'))
print(name.count("a"))
print(name.endswith('li'))
print(work.startswith('bane'))
print(work.find('z'))
print(work.index('b'))
print(work.isalnum())
work.isalpha()
"""print(college+name+work)
print(f"I am {name} studing in {college} got an {package: .2f} in {work}.")
name = input("Please enter the name here")
print(name)
length = len(college)
def eachchar(college):
    for ele in college:
        print(ele)
        if 'z' not in college:
            break
    
    else:
        print("Nothing is left to print")
eachchar(college)
print(length)
print(college[1:16])
print(college[:])
print(college[-length:-1])
#we have to store the changed string in new one other wise the change don't consider
print(college.lower())
print(college.upper())
print(college.strip(''))
terms = college.split(" ")

print('--'.join(terms))
print(terms)"""
#print(college.replace('of','zl'))
