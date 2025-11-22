package main.solver;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;

public class Solver {

    private Node startNode;

    public Function<State, List<Action>> getPossibleActions;

    public BiFunction<State, Action, State> applyAction;

    public Predicate<State> isGoalState;

    //---------------------------------------
    Queue<Node> nodeQueue;
    HashSet<State> visitedStates;


    Solver(
            State initialState,
            Predicate<State> isGoalState,
            Function<State, List<Action>> getPossibleActions
    ) {
        this.startNode = new Node(initialState, null, null);
        this.isGoalState = isGoalState;
        this.getPossibleActions = getPossibleActions;

        this.nodeQueue = new ArrayDeque<>();
        this.nodeQueue.add(startNode);
        this.visitedStates = new HashSet<>();
        this.visitedStates.add(initialState);
    }

    public List<State> solve() {

        while(!nodeQueue.isEmpty()){
            Node currentNode = nodeQueue.remove();
            State currentState = currentNode.getState();

            List<Action> possibleActions = getPossibleActions.apply(currentState);

            for(Action action : possibleActions){
                State newState = applyAction.apply(currentState, action);
                if(isGoalState.test(newState)){
                    // TODO: Return the path
                }
                if(!visitedStates.contains(newState)){
                    visitedStates.add(newState);
                    nodeQueue.add(new Node(newState, action, currentNode));
                }
            }
        }
        return null;
    }
}
