#include "ReadTXTFile.h"
#include <string.h>

int main() {
    stringArray arr = fileToStringArray("Input11.txt");

    int64_t acc = 2026;

    for (size_t i = 0; i < arr.rows; i++) {
        stringArray lSplit = divideString(arr.arr[i], " ");
        if (lSplit.rows >= 2) {
            int64_t first;
            if (strcmp(lSplit.arr[2], "acc")) {
                first = (int64_t)strtoll(lSplit.arr[2], NULL, 10);
            } else {
                first = acc;
            }
            int64_t second;
            if (strcmp(lSplit.arr[4], "acc")) {
                second = (int64_t)strtoll(lSplit.arr[4], NULL, 10);
            } else {
                second = acc;
            }
            int64_t potentialNewResult;
            if (strlen(lSplit.arr[3]) == 1) {
                if (lSplit.arr[3][0] == '+') {
                    potentialNewResult = first + second;
                } else {
                    potentialNewResult = first - second;
                }
            } else {
                puts("Invalid operator!\n");
                freeStringArray(&lSplit);
                freeStringArray(&arr);
                return 1;
            }

            if (lSplit.rows > 5) {
                int64_t firstComp;
                if (strcmp(lSplit.arr[6], "acc")) {
                    firstComp = (int64_t)strtoll(lSplit.arr[6], NULL, 10);
                } else {
                    firstComp = acc;
                }
                int64_t secondComp;
                if (strcmp(lSplit.arr[8], "acc")) {
                    secondComp = (int64_t)strtoll(lSplit.arr[8], NULL, 10);
                } else {
                    secondComp = acc;
                }
                if (strlen(lSplit.arr[7]) == 1) {
                    if ((lSplit.arr[7][0] == '>' && firstComp > secondComp) || (lSplit.arr[7][0] == '<' && firstComp < secondComp)) {
                        acc = potentialNewResult;
                    }
                } else {
                    puts("Invalid comparison operator!\n");
                    freeStringArray(&lSplit);
                    freeStringArray(&arr);
                    return 1;
                }
            } else {
                acc = potentialNewResult;
            }
        }
        freeStringArray(&lSplit);
    }

    printf("Part1: %li\n", acc);

    freeStringArray(&arr);

    return 0;
}
