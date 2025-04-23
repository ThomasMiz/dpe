class CounterModel {
    constructor() {
        this.count = 0;
        this.listeners = [];
    }

    increment() {
        this.count++;
        this.notifyListeners();
    }

    getCount() {
        return this.count;
    }

    addListener(listener) {
        this.listeners.push(listener);
    }

    notifyListeners() {
        this.listeners.forEach(listener => listener(this.count));
    }
}
