#include <stdio.h>

int main() {
    int w, n, i, f[50];
    printf("Enter window size: ");
    scanf("%d", &w);
    printf("Enter number of frames: ");
    scanf("%d", &n);
    printf("Enter the frames: ");
    for (i = 0; i < n; i++)
        scanf("%d", &f[i]);

    for (i = 0; i < n; i++) {
        printf("%d ", f[i]);
        if ((i + 1) % w == 0 || i == n - 1)   // window full or last frame
            printf("\nACK received\n");
    }
    return 0;
}
