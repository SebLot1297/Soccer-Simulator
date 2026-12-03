# Soccer Simulator Roadmap

## Phase 1: Match initialization
Successfully initialize a complete match.

- [ ] Finish reading roster input files
- [ ] Finish reading tactical input files
- [ ] Initialize both teams
- [ ] Determine kickoff possession
- [ ] Validate initial player positioning
- [ ] Assign initial ball possession

## Phase 2: Core simulation loop
Make simulated time advance correctly.

- [ ] Implement the 0.25-second slice loop
- [ ] Track elapsed match time
- [ ] Track each player's current action
- [ ] Track remaining action duration
- [ ] Separate decision and state-update stages
- [ ] Establish a single source of truth for possession

## Phase 3: Movement and ball mechanics
Make players and the ball physically interact.

- [ ] Player movement and speed
- [ ] Movement direction
- [ ] Ball movement and velocity
- [ ] Passing to a stationary teammate
- [ ] Receiving and controlling the ball
- [ ] Basic interception detection

## Phase 4: Player perception
Determine what information a player has access to.

- [ ] Player facing direction
- [ ] Angular field of vision
- [ ] Distance-based awareness
- [ ] Detect visible teammates and opponents
- [ ] Basic scanning behavior
- [ ] Last-known-position memory

## Phase 5: Decision-making
Allow players to independently select actions.

- [ ] Generate possible actions
- [ ] Filter out unsuitable actions
- [ ] Calculate probability of success
- [ ] Calculate risk and reward
- [ ] Evaluate match context and tactics
- [ ] Select an action

## Phase 6: Football behavior
Allow continuous football to emerge.

- [ ] Passing and receiving
- [ ] Off-ball attacking movement
- [ ] Defensive positioning
- [ ] Tracking runs and pressing
- [ ] Dribbling and tackling
- [ ] Shooting and goalkeeping
- [ ] Transitions between attack and defense

## Phase 7: Complete match
Simulate a full 90-minute match.

- [ ] Goals and score tracking
- [ ] Out-of-bounds detection
- [ ] Restarts and set pieces
- [ ] Halftime and switching sides
- [ ] Offside and basic fouls
- [ ] Match statistics and event logging

## Phase 8: Realism and validation
Make results statistically and tactically believable.

- [ ] Repeatable random seeds
- [ ] Run simulations in batches
- [ ] Compare outcomes with real matches
- [ ] Test attribute sensitivity
- [ ] Test tactical sensitivity
- [ ] Calibrate probabilities and behavior
