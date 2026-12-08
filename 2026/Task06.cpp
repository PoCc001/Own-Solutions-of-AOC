#include "ReadTXTFile.h"
#include <iostream>
#include <map>
#include <set>
#include <vector>
#include <string>
#include <cmath>
#include <utility>

// Uses C++23 features!

void fixPoint(std::map<unsigned, std::pair<int, int>>& coords, unsigned p, int x, int y) {
    int xDiff = x - coords[p].first;
    int yDiff = y - coords[p].second;
    
    for (auto& [key, value] : coords) {
        value.first += xDiff;
        value.second += yDiff;
    }
}

void rotateClockwiseAroundPoint(std::map<unsigned, std::pair<int, int>>& coords, unsigned p) {
    int pX = coords[p].first;
    int pY = coords[p].second;
    for (auto& [key, value] : coords) {
        int xDiff = pX - value.first;
        int yDiff = pY - value.second;
        value.first = pX + yDiff;
        value.second = pY - xDiff;
    }
}

int main() {
    aoc::stringArray arr = aoc::fileToStringArray("Input06.txt");
    std::map<unsigned int, std::set<unsigned int>> gridMap{};
    
    for (size_t i = 0; i < arr.size(); i++) {
        aoc::stringArray lineSplit = aoc::divideString(arr[i], "-");
        if (lineSplit.size() == 2) {
            unsigned int node = (unsigned int)std::stoi(lineSplit[0]);
            aoc::stringArray nodeStrings = aoc::divideString(lineSplit[1], ",");
            std::set<unsigned int> nodes{};
            for (size_t j = 0; j < nodeStrings.size(); j++)  {
                nodes.insert((unsigned int)std::stoi(nodeStrings[j]));
            }
            if (gridMap.contains(node)) {
                for (const unsigned int& n : nodes) {
                    gridMap[node].insert(n);
                }
            } else {
                gridMap[node] = nodes;
            }
            for (const unsigned int& n : nodes) {
                if (gridMap.contains(n)) {
                   gridMap[n].insert(node);
                } else {
                    std::set<unsigned int> nodes2{};
                    nodes2.insert(node);
                    gridMap[n] = nodes2;
                }
            }
        }
    }
    
    std::vector<unsigned int> edgeNodes{};
    for (const auto& [key, value] : gridMap) {
        if (value.size() == 2) {
            edgeNodes.push_back(key);
        }
    }
    unsigned int edgeNode = edgeNodes[3];
    
    unsigned int lastNode = edgeNode;
    std::set<unsigned int> visitedNodes{};
    visitedNodes.insert(edgeNode);
    std::vector<unsigned int> tmpVisitedNodes{};
    tmpVisitedNodes.push_back(edgeNode);
    unsigned int sideLength = (unsigned int)(sqrt(gridMap.size())) - 1;
    unsigned int currCircumference = sideLength * 4 - 1;
    std::vector<unsigned int> lightSequence{};
    lightSequence.push_back(edgeNode);
    
    while (visitedNodes.size() < gridMap.size()) {
        unsigned int smallest = 0;
        size_t smallestSize = gridMap.size();
        for (const auto& n : gridMap[lastNode]) {
            size_t nSize = 0;
            if (!visitedNodes.contains(n)) {
                for (const auto& n2: gridMap[n]) {
                    bool tmpVisitedNodesContainsN2 = false;
                    for (const auto& n3 : tmpVisitedNodes) {
                        if (n2 == n3) {
                            tmpVisitedNodesContainsN2 = true;
                            break;
                        }
                    }
                    if (!visitedNodes.contains(n2) || tmpVisitedNodesContainsN2) {
                        nSize++;
                    }
                }
                if (nSize < smallestSize) {
                    smallest = n;
                    smallestSize = nSize;
                }
            }
        }
        currCircumference--;
        if (currCircumference == 0) {
            sideLength -= 2;
            currCircumference = sideLength * 4;
            tmpVisitedNodes.clear();
        }
        lastNode = smallest;
        visitedNodes.insert(smallest);
        lightSequence.push_back(smallest);
        tmpVisitedNodes.push_back(smallest);
        if (tmpVisitedNodes.size() > sideLength * 2) {
            tmpVisitedNodes.erase(tmpVisitedNodes.begin());
        }
    }
    visitedNodes.clear();
    tmpVisitedNodes.clear();
    
    std::cout << "Part 1: " << lastNode << std::endl;
    
    
    sideLength = (unsigned int)(sqrt(gridMap.size())) - 1;
    unsigned int layer = 0;
    unsigned int phase = 0;
    int x = 0;
    int y = 0;
    std::map<unsigned int, std::pair<int, int>> relativeCoords{};
    relativeCoords[edgeNode] = std::pair{x, y};
    for (size_t i = 1; i < lightSequence.size(); i++) {
        switch (phase) {
            case 0:
                x++;
                if (x >= sideLength - layer) {
                    phase = 1;
                }
                break;
            case 1:
                y++;
                if (y >= sideLength - layer) {
                    phase = 2;
                }
                break;
            case 2:
                x--;
                if (x <= layer) {
                    phase = 3;
                }
                break;
            default:
                y--;
                if (y <= layer + 1) {
                    phase = 0;
                    layer++;
                }
        }
        relativeCoords[lightSequence[i]] = std::pair{x, y};
    }
    
    std::map<unsigned int, std::pair<int, int>> relativeCoords2{};
    std::map<unsigned int, std::pair<int, int>> relativeCoords3{};
    std::map<unsigned int, std::pair<int, int>> relativeCoords4{};
    for (const auto& [key, value] : relativeCoords) {
        relativeCoords2[key] = std::pair{-value.first, value.second};
        relativeCoords3[key] = std::pair{value.first, -value.second};
        relativeCoords4[key] = std::pair{-value.first, -value.second};
    }

    for (size_t i = 0; i <= 4; i++) {
    fixPoint(relativeCoords, 1, 47, 30);
    fixPoint(relativeCoords2, 1, 47, 30);
    fixPoint(relativeCoords3, 1, 47, 30);
    fixPoint(relativeCoords4, 1, 47, 30);
    
    std::cout << "1: " << relativeCoords[1].first << ", " << relativeCoords[1].second << std::endl;
    std::cout << "2: " << relativeCoords[2].first << ", " << relativeCoords[2].second << std::endl;
    std::cout << "3: " << relativeCoords[3].first << ", " << relativeCoords[3].second << std::endl;
    std::cout << "2026: " << relativeCoords[2026].first << ",  " << relativeCoords[2026].second << std::endl;
    
    std::cout << "1: " << relativeCoords2[1].first << ", " << relativeCoords2[1].second << std::endl;
    std::cout << "2: " << relativeCoords2[2].first << ", " << relativeCoords2[2].second << std::endl;
    std::cout << "3: " << relativeCoords2[3].first << ", " << relativeCoords2[3].second << std::endl;
    std::cout << "2026: " << relativeCoords[2026].first << ",  " << relativeCoords[2026].second << std::endl;
    
    std::cout << "1: " << relativeCoords3[1].first << ", " << relativeCoords3[1].second << std::endl;
    std::cout << "2: " << relativeCoords3[2].first << ", " << relativeCoords3[2].second << std::endl;
    std::cout << "3: " << relativeCoords3[3].first << ", " << relativeCoords3[3].second << std::endl;
    std::cout << "2026: " << relativeCoords[2026].first << ",  " << relativeCoords[2026].second << std::endl;
    
    std::cout << "1: " << relativeCoords4[1].first << ", " << relativeCoords4[1].second << std::endl;
    std::cout << "2: " << relativeCoords4[2].first << ", " << relativeCoords4[2].second << std::endl;
    std::cout << "3: " << relativeCoords4[3].first << ", " << relativeCoords4[3].second << std::endl;
    std::cout << "2026: " << relativeCoords[2026].first << ",  " << relativeCoords[2026].second << std::endl;
    rotateClockwiseAroundPoint(relativeCoords, 1);    
    rotateClockwiseAroundPoint(relativeCoords2, 1);
    rotateClockwiseAroundPoint(relativeCoords3, 1);
    rotateClockwiseAroundPoint(relativeCoords4, 1);
    }

    std::cout << "Part 2: Study the other outputs and select the correct one! It's a bit dumb, but it worked for me!" << std::endl;
    
    return 0;
}
