int cmp(const void* a, const void* b) {
    return (*(int*)a - *(int*)b);
}

int numRescueBoats(int* people, int peopleSize, int limit) {
    qsort(people, peopleSize, sizeof(int), cmp);
    
    int boat = 0;
    int light = 0, heavy = peopleSize - 1;
    
    while (light <= heavy) {
        if (people[light] + people[heavy] <= limit) {
            light++;
        }
        heavy--;
        boat++;
    }
    return boat;
}
