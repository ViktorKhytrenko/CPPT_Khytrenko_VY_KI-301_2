import solution

txtFile = "Lab8/result.txt"
binFile = "Lab8/result.bin"

solution.solution(txtFile, binFile)

print(f"\nВміст файлу {txtFile}:")
print(solution.read_txt(txtFile))

solution.read_binary(binFile)
