/* calculator.c */

#include <stdio.h>
#include "mathlib.h"

void display_menu(void) {
    printf("==============================\n");
    printf("    Simple Calculator\n");
    printf("==============================\n");
    printf("  1. Add\n");
    printf("  2. Subtract\n");
    printf("  3. Quit\n");
    printf("==============================\n");
    printf("  Choose an option (1-3): ");
}

int get_numbers(double *a, double *b) {
    printf("  Enter first number:  ");
    if (scanf("%lf", a) != 1) return 0;

    printf("  Enter second number: ");
    if (scanf("%lf", b) != 1) return 0;

    return 1;
}

int main(void) {
    int choice;
    double a, b, result;

    while (1) {
        display_menu();

        if (scanf("%d", &choice) != 1) {
            printf("\n  Invalid input. Please enter a number.\n\n");
            while (getchar() != '\n');   /* clear input buffer */
            continue;
        }

        switch (choice) {
            case 1:
                printf("\n  [+] Addition\n");
                if (!get_numbers(&a, &b)) {
                    printf("  Invalid input.\n\n");
                    while (getchar() != '\n');
                    break;
                }
                result = add(a, b);
                printf("\n  %.2f + %.2f = %.2f\n\n", a, b, result);
                break;

            case 2:
                printf("\n  [-] Subtraction\n");
                if (!get_numbers(&a, &b)) {
                    printf("  Invalid input.\n\n");
                    while (getchar() != '\n');
                    break;
                }
                result = subtract(a, b);
                printf("\n  %.2f - %.2f = %.2f\n\n", a, b, result);
                break;

            case 3:
                printf("\n  Goodbye!\n\n");
                return 0;

            default:
                printf("\n  Invalid choice. Please select 1, 2, or 3.\n\n");
                break;
        }
    }

    return 0;
}