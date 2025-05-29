class MatchCounterView {
    constructor(model) {
        this.model = model;
        this.updateView = this.updateView.bind(this);
        model.addListener(this.updateView);
        this.container = document.createElement('div');
        this.container.id = 'squares-container';
        document.body.appendChild(this.container);
        this.render();
    }

    updateView(count) {
        this.render();
    }

    render() {
        // Function to create a match element
        const createMatch = (orientation) => {
            const match = document.createElement('div');
            match.classList.add('match', orientation);
            return match;
        };

        // Function to create a square container
        const createSquare = () => {
            const square = document.createElement('div');
            square.classList.add('square');
            return square;
        };

        this.container.innerHTML = '';

        let currentSquare = null;
        let matchesInCurrentSquare = 0;
        const matchOrientations = ['horizontal', 'vertical', 'horizontal', 'vertical'];
        const count = this.model.getCount();

        for (let i = 1; i <= count; i++) {
            if (matchesInCurrentSquare === 0) {
                currentSquare = createSquare();
                this.container.appendChild(currentSquare);
            }

            const orientationIndex = matchesInCurrentSquare;
            const orientation = matchOrientations[orientationIndex];
            currentSquare.appendChild(createMatch(orientation));

            matchesInCurrentSquare = (matchesInCurrentSquare + 1) % 4;
        }
    }
}
