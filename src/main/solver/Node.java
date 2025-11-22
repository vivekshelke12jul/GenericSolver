package main.solver;

public class Node {
    State state;
    Action action;
    Node parent;

    Node(State state, Action action, Node parent) {
        this.state = state;
        this.action = action;
        this.parent = parent;
    }

    public State getState() {
        return state;
    }
    public Action getAction() {
        return action;
    }
    public Node getParent() {
        return parent;
    }
}
