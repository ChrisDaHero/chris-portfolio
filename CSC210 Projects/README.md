When I ran the TIME method these where the speeds I got when implementing 
big11.mtx!
heuristic: cost = 3.3969307170000005, 0.670401 milliseconds
backtrack: cost = 1.356677535, 1112.7916 milliseconds
mine: cost = 3.3969307170000005, 0.086893 milliseconds
The Hueristic Approach had a very good speed due to the method being a good 
standard way of evaluating each Node and which path would be shortest leading
to good results! The backtracking method though in comparison was incredibly 
slow as the method requires you to bruteforce through each path to find the 
shortest way around each Node! My own method on the otherhand I feel combines
the most efficent aspects of both methods to create speeds that outperform 
both the hueristic and backtracking methods.
