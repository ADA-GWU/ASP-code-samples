#include <stdio.h>

int main() {
    double a = 0.1;
    double b = 0.2;

    printf("a + b = %.32f\n", a + b);

    if ((a + b) == 0.3)
        printf("Equal\n");
    else
        printf("Not equal\n");

    return 0;
}

